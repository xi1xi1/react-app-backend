package com.example.quiz1.service;

import com.example.quiz1.model.Result;
import com.example.quiz1.model.question.QSBean;
import com.example.quiz1.model.question.QSBeanOut;
import com.example.quiz1.model.question.QSBeanOutManage;
import com.example.quiz1.model.question.QSBeanPage;

import java.util.List;

public interface QuestionService {
    public int insertQuestion(QSBean qsBean);

    public boolean delQuestion(Integer id);

    public List<QSBeanOut> getQuestions();

    public QSBeanPage page(Integer page, Integer pageSize);

    public  List<QSBeanOutManage> findByName(String keyword);

    Result updateQuestion(Long id, String question, String optiona, String optionb, String optionc, String optiond, String answer);

}
