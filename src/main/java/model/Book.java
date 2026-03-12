package model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Book {
    private Long id;
    private String name;
    private LocalDate publishedYear;
    private int price;
    private Long authorId;


}
