package com.example.weatherdiary.controller;

import com.example.weatherdiary.entity.Diary;
import com.example.weatherdiary.service.DiaryService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/diary")
public class DiaryController {

    private final DiaryService diaryService;

    public DiaryController(DiaryService diaryService) {
        this.diaryService = diaryService;
    }

    // POST /create/diary
    @PostMapping("/create/diary")
    public ResponseEntity<Diary> createDiary(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            @RequestParam String text) {
        Diary createdDiary = diaryService.createDiary(date, text);
        return ResponseEntity.ok(createdDiary);
    }

    // GET /read/diary?date=yyyy-MM-dd
    @GetMapping("/read/diary")
    public ResponseEntity<List<Diary>> getDiariesByDate(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        List<Diary> diaries = diaryService.getDiariesByDate(date);
        return ResponseEntity.ok(diaries);
    }

    // GET /read/diaries?startDate=yyyy-MM-dd&endDate=yyyy-MM-dd
    @GetMapping("/read/diaries")
    public ResponseEntity<List<Diary>> getDiariesByPeriod(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        List<Diary> diaries = diaryService.getDiariesByPeriod(startDate, endDate);
        return ResponseEntity.ok(diaries);
    }

    // PUT /update/diary
    @PutMapping("/update/diary")
    public ResponseEntity<Diary> updateDiary(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            @RequestParam String text) {
        Diary updatedDiary = diaryService.updateDiary(date, text);
        return ResponseEntity.ok(updatedDiary);
    }

    // DELETE /delete/diary?date=yyyy-MM-dd
    @DeleteMapping("/delete/diary")
    public ResponseEntity<Void> deleteDiary(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        diaryService.deleteDiary(date);
        return ResponseEntity.noContent().build();
    }
}