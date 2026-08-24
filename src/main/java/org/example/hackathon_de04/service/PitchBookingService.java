package org.example.hackathon_de04.service;

import lombok.RequiredArgsConstructor;
import org.example.hackathon_de04.model.entity.Pitch;
import org.example.hackathon_de04.model.entity.PitchType;
import org.example.hackathon_de04.repository.PitchRepository;
import org.example.hackathon_de04.repository.PitchTypeRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class PitchBookingService {
    private final PitchRepository pitchRepository;
    private  final PitchTypeRepository pitchTypeRepository;

    @Tool(description = "Tìm kiếm sân bóng theo tên ")
    public String searchPitchByName(
            @ToolParam(description = "Bạn là 1 AI thông minh , hãy tìm kiếm tên của sân bóng còn trống và trả về : Tên phòng , giá phòng , số giờ còn trống , loại sân " )
            String keyword
    ){
        return pitchRepository.findAllByName(keyword);
    }

    @Tool(description = "Tìm kiếm kiếm danh sách sân bóng theo tên ")
    List<PitchType> getAllPitchTypeByName(
            @ToolParam(description = "Bạn là 1 AI thông minh , hãy tìm kiếm các sân bóng có cùng tên , trả về : loại sân , giá và số giừo còn trống")
            String name){
            return pitchTypeRepository.findAllByName(name);
    }





}
