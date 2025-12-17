package com.ormexam.orm.Entities;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

  @Id
  @Column(name = "id")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @JsonProperty("first_name")
  @Column(name = "first_name", nullable = false)
  private String firstName;

  @JsonProperty("last_name")
  @Column(name = "last_name", nullable = false)
  private String lastName;

  @JsonFormat(pattern = "yyyy-MM-dd")
  @Column(name = "birth-day", nullable = true)
  private Date birthDay;

}
