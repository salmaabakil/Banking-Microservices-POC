import os

OPENAI_API_KEY = os.getenv("OPENAI_API_KEY")
EMBEDDING_MODEL = os.getenv("EMBEDDING_MODEL", "text-embedding-3-small")  # openai
LLM_MODEL = os.getenv("LLM_MODEL", "gpt-4o")
VECTOR_STORE_PATH = os.getenv("VECTOR_STORE_PATH", "data/faiss_index")
TOP_K = int(os.getenv("TOP_K", "4"))
