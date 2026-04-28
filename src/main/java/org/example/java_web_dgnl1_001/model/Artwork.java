package org.example.java_web_dgnl1_001.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "artworks")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Artwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 5, max = 150, message = "Tiêu đề chỉ từ 5-150 kí tự")
    @NotBlank(message = "Tiêu đề không được để trống")
    @Column(name = "title", length = 150)
    private String title;

    @NotBlank(message = "Tên tác giả không được để trống")
    @Column(name = "artist")
    private String artist;

    @NotNull(message = "Ngày ra mắt không được để trống")
    @PastOrPresent(message = "Ngày ra mắt không được là ngày trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "date")
    private LocalDate date;
}
