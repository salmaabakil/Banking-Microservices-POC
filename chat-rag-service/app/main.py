from fastapi import FastAPI, UploadFile, File, HTTPException, Body
from fastapi.responses import JSONResponse
import shutil
import uuid
from rag import ingest_documents_from_pdf, make_chain
from langchain.docstore.document import Document
import os

app = FastAPI(title="RAG Chat Service")

# In-memory mapping of doc_id -> vectorstore
INDEXES = {}

@app.post("/ingest")
async def ingest(file: UploadFile = File(...), title: str = "document"):
    # save file
    tmp_name = f"/tmp/{uuid.uuid4()}_{file.filename}"
    with open(tmp_name, "wb") as buffer:
        shutil.copyfileobj(file.file, buffer)
    meta = {"title": title, "source": file.filename}
    db = ingest_documents_from_pdf(tmp_name, meta)
    doc_id = str(uuid.uuid4())
    INDEXES[doc_id] = db
    return {"status": "ok", "doc_id": doc_id, "source": file.filename}

@app.post("/chat")
async def chat(doc_id: str = Body(...), question: str = Body(...), history: list = Body(default=[])):
    if doc_id not in INDEXES:
        raise HTTPException(status_code=404, detail="Document not found. Ingest first.")
    db = INDEXES[doc_id]
    chain = make_chain(db)
    res = chain({"question": question, "chat_history": history})
    # build response
    return JSONResponse({
        "answer": res["answer"],
        "source_documents": [
            {"page_content": d.page_content[:500], "metadata": d.metadata} for d in res.get("source_documents", [])
        ],
        "chat_history": res.get("chat_history", [])
    })
