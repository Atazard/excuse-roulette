package com.atazard.excuse_roulette.excuse.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "excuses")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Excuse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Excuse text is required")
    @Size(max = 255, message = "Excuse text must not exceed 255 characters")
    @Column(name = "text", nullable = false)
    private String excuseText;

    @NotNull(message = "Excuse category is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 30)
    private ExcuseCategory excuseCategory;

    @NotNull(message = "Excuse severity is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "severity", nullable = false, length = 30)
    private ExcuseSeverity excuseSeverity;

    @Builder
    public Excuse(String excuseText, ExcuseCategory excuseCategory, ExcuseSeverity excuseSeverity) {
        this.excuseText = excuseText;
        this.excuseCategory = excuseCategory;
        this.excuseSeverity = excuseSeverity;
    }
}
