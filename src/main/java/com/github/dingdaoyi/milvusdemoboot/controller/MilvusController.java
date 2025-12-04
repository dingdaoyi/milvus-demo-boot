package com.github.dingdaoyi.milvusdemoboot.controller;


import com.github.dingdaoyi.milvusdemoboot.service.MilvusService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/milvus")
@AllArgsConstructor
public class MilvusController {

    private final MilvusService milvusService;

    @Operation(summary ="上传文件解析")
    @PostMapping("/file/upload")
    public ResponseEntity<Void> uploadFile(@RequestParam("file") MultipartFile file) {
        TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(file.getResource());
        List<Document> documents = tikaDocumentReader.read();
        milvusService.saveDocument(documents);
        return ResponseEntity.ok().build();
    }

    @Operation(summary ="搜索文档")
    @GetMapping("/data/search")
    public ResponseEntity<List<Document>> searchData(@RequestParam String data) {
        List<Document> result= milvusService.searchData(data);
        return ResponseEntity.ok(result);
    }


}
