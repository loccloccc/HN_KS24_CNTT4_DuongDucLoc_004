package org.example.hackathon_de04.controller;

import lombok.RequiredArgsConstructor;
import org.example.hackathon_de04.model.entity.Pitch;
import org.example.hackathon_de04.repository.PitchRepository;
import org.example.hackathon_de04.service.PitchBookingService;
import org.hibernate.query.sqm.tree.expression.Conversion;
import org.jspecify.annotations.Nullable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/pitchs")

public class PitchController {
    private final PitchBookingService pitchBookingService;
    private final PitchRepository pitchRepository;
    private final ChatClient chatClient;

    public PitchController(PitchBookingService pitchBookingService, PitchRepository pitchRepository, ChatClient chatClient) {
        this.pitchBookingService = pitchBookingService;
        this.pitchRepository = pitchRepository;
        this.chatClient = chatClient;
    }

    @GetMapping
    public List<Pitch> getAllPitchs() {
        return pitchRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pitch> getPitchById(@PathVariable Long id) {
        Pitch pitch = pitchRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sản phẩm"));
        return ResponseEntity.ok(pitch);
    }


    @PostMapping("/getByName")
    public String getPitchByName(
            @RequestBody Conversion conversionId,
            @RequestBody String keyword
            ){
        return chatClient.prompt()
                .user(keyword)
                .advisors(a -> a.param("chat_memory_conversation_id",conversionId))
                .system("""
                        Bạn là 1 AI , hãy trả lời theo các tool yêu cầu của tool tìm kiếm sân bóng còn trống 
                        """)
                .tools(pitchBookingService.searchPitchByName(keyword))
                .call()
                .content();
    }


}
