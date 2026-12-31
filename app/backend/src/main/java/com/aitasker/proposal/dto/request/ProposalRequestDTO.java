// ProposalRequestDTO.java
package com.aitasker.proposal.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProposalRequestDTO {

    @NotNull(message = "Job ID không được để trống")
    private Long jobId;

    @NotNull(message = "Giá thầu không được để trống")
    @Min(value = 0, message = "Giá thầu không được âm")
    private BigDecimal bidAmount;

    @NotBlank(message = "Thư giới thiệu không được để trống")
    @Size(max = 5000, message = "Thư giới thiệu không được vượt quá 5000 ký tự")
    private String coverLetter;

    @NotNull(message = "Thời gian hoàn thành không được để trống")
    @Min(value = 1, message = "Thời gian hoàn thành phải lớn hơn 0")
    private Integer duration;

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
}
