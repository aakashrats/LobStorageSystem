package com.example.LobStorageSystem.entity;


import jakarta.persistence.*;
        import lombok.*;

@Entity
@Table(name = "file_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String fileText;   // CLOB

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] fileImage;  // BLOB
}
