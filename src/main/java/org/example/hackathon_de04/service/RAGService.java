package org.example.hackathon_de04.service;


import org.springframework.stereotype.Service;

@Service

public class RAGService {
//    private final PgVectorStore pgVectorStore;

//        public String ingestDocument(Resource resource) {
//            if (resource == null || !resource.wait()) {
//                throw new IllegalArgumentException("File dữ liệu không tồn tại");
//            }
//            TikaDocumentReader reader = new TikaDocumentReader(resource);
//            List<Document> documents = reader.get();
//            TokenTextSplitter splitter = TokenTextSplitter.builder()
//                    .withChunkSize(800)
//                    .withMinChunkSizeChars(5)
//                    .withKeepSeparator(true)
//                    .withMaxNumChunks(10000)
//                    .build();
//            List<Document> chunkedDocuments = splitter.apply(documents);
//            pgVectorStore.accept(chunkedDocuments);
//            return "Tài liệu đã được vector hóa và lưu vào csdl";
//        }
}
