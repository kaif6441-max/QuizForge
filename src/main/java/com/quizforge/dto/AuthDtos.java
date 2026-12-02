package com.quizforge.dto;
import jakarta.validation.constraints.*;
public class AuthDtos {
 public record Register(@NotBlank @Size(max=80) String name,@Email @NotBlank String email,@Size(min=8,max=72) String password){}
 public record Login(@Email @NotBlank String email,@NotBlank String password){}
 public record UserView(Long id,String name,String email,String role){}
}
