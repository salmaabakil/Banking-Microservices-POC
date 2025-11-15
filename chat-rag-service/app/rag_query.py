from langchain.chains import ConversationalRetrievalChain
from langchain.chat_models import ChatOpenAI  # si OpenAI
from langchain.llms import OpenAI  # ou HuggingFaceHub
from config import LLM_MODEL, OPENAI_API_KEY, TOP_K

def make_chain(vectorstore):
    # Choix du LLM : ChatOpenAI ou OpenAI LLM wrapper
    llm = ChatOpenAI(model_name=LLM_MODEL, openai_api_key=OPENAI_API_KEY, temperature=0.0)
    retriever = vectorstore.as_retriever(search_kwargs={"k": TOP_K})
    chain = ConversationalRetrievalChain.from_llm(llm, retriever)
    return chain

def query_chain(chain, question: str, chat_history: list = None):
    chat_history = chat_history or []
    result = chain({"question": question, "chat_history": chat_history})
    # result contient 'answer' et 'source_documents'
    return result
