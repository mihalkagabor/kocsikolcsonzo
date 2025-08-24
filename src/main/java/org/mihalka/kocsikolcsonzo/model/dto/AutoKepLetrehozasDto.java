package org.mihalka.kocsikolcsonzo.model.dto;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class AutoKepLetrehozasDto {
    private Long kedvencAutoId;
    private byte[] kepTartalom;
}
