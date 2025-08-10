package com.example.weatherdiary.service;

import com.example.weatherdiary.entity.Diary;
import com.example.weatherdiary.entity.Weather;
import com.example.weatherdiary.repository.DiaryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DiaryService {

    private final DiaryRepository diaryRepository;
    private final WeatherService weatherService;

    // 생성자 주입
    public DiaryService(DiaryRepository diaryRepository, WeatherService weatherService) {
        this.diaryRepository = diaryRepository;
        this.weatherService = weatherService;
    }

    /**
     * 일기 생성: 날짜와 텍스트를 받아, 외부 API를 통해 날씨 정보를 가져와 함께 저장
     */
    @Transactional
    public Diary createDiary(LocalDate date, String text) {
        // 날짜를 문자열로 변환해 WeatherService에서 날씨 정보 조회
        Weather weather = weatherService.getWeather(date.toString());

        // Diary 엔티티 생성 및 세팅
        Diary diary = new Diary();
        diary.setDate(date);
        diary.setText(text);
        diary.setWeather(weather);

        // 저장 후 반환
        return diaryRepository.save(diary);
    }

    /**
     * 특정 날짜의 일기 리스트 조회
     */
    @Transactional(readOnly = true)
    public List<Diary> getDiariesByDate(LocalDate date) {
        return diaryRepository.findByDate(date);
    }

    /**
     * 특정 기간 내 일기 리스트 조회
     */
    @Transactional(readOnly = true)
    public List<Diary> getDiariesByPeriod(LocalDate startDate, LocalDate endDate) {
        return diaryRepository.findAllByDateBetween(startDate, endDate);
    }

    /**
     * 특정 날짜의 첫 번째 일기 수정
     */
    @Transactional
    public Diary updateDiary(LocalDate date, String text) {
        Diary diary = diaryRepository.findFirstByDate(date)
                .orElseThrow(() -> new RuntimeException("해당 날짜의 일기가 없습니다."));
        diary.setText(text);
        return diaryRepository.save(diary);
    }

    /**
     * 특정 날짜의 모든 일기 삭제
     */
    @Transactional
    public void deleteDiary(LocalDate date) {
        diaryRepository.deleteAllByDate(date);
    }
}