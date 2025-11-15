from langchain.embeddings.openai import OpenAIEmbeddings
from langchain_community.vectorstores import FAISS
from langchain.schema import Document

import os
from config import OPENAI_API_KEY, EMBEDDING_MODEL, VECTOR_STORE_PATH

def build_or_load_faiss(docs: list[Document], persist_path=VECTOR_STORE_PATH):
    embeddings = OpenAIEmbeddings(model=EMBEDDING_MODEL, openai_api_key=OPENAI_API_KEY)
    if os.path.exists(persist_path + "/index"):
        db = FAISS.load_local(persist_path, embeddings)
    else:
        db = FAISS.from_documents(docs, embeddings)
        db.save_local(persist_path)
    return db

def ingest_documents_from_pdf(file_path: str, meta: dict):
    from storage import extract_text_from_pdf, split_text
    text = extract_text_from_pdf(file_path)
    chunks = split_text(text)
    docs = [Document(page_content=c, metadata=meta) for c in chunks]
    db = build_or_load_faiss(docs)
    return db
