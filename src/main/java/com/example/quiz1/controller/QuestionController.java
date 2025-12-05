package com.example.quiz1.controller;

import com.example.quiz1.model.*;
import com.example.quiz1.model.question.QSBean;
import com.example.quiz1.model.question.QSBeanOut;
import com.example.quiz1.model.question.QSBeanOutManage;
import com.example.quiz1.model.question.QSBeanPage;
import com.example.quiz1.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping("/addQuestion")
    public Result addQuestion(
            @RequestParam String question,
            @RequestParam String optiona,
            @RequestParam String optionb,
            @RequestParam String optionc,
            @RequestParam String optiond,
            @RequestParam String answer) {

        QSBean qsBean = new QSBean();
        qsBean.setQuestion(question);
        qsBean.setOptiona(optiona);
        qsBean.setOptionb(optionb);
        qsBean.setOptionc(optionc);
        qsBean.setOptiond(optiond);
        qsBean.setAnswer(answer);

        int result = questionService.insertQuestion(qsBean);
        if (result > 0) {
            return Result.success("插入新问题成功");
        } else {
            return Result.error("插入失败");
        }
    }

    @GetMapping ("/delQuestion")
    public Result deleteQuestion(Integer id) {
        boolean success = questionService.delQuestion(id);
        if (success) {
            return Result.success("用户成功删除");
        }
        return Result.error("用户不存在或已被删除");
    }

    @GetMapping("/getQuestion")
    public Result getQuestion() {
        List<QSBeanOut> qsBeanOut = questionService.getQuestions();
        return Result.success(qsBeanOut);
    }

    @GetMapping("/questions")
    public Result getPage(@RequestParam(defaultValue="1")Integer page, @RequestParam(defaultValue="5")Integer pageSize){
        QSBeanPage qsBeanPage=questionService.page(page, pageSize);
        return Result.success(qsBeanPage);
    }

    @GetMapping("/findQuestion")
    public Result getUser(String keyword){
        List<QSBeanOutManage> qsBeanOut=questionService.findByName(keyword);
        return Result.success(qsBeanOut);
    }

    // QuestionController.java
    @PostMapping("/updateQuestion")
    public Result updateQuestion(@RequestParam Long id,
                                 @RequestParam String question,
                                 @RequestParam String optiona,
                                 @RequestParam String optionb,
                                 @RequestParam String optionc,
                                 @RequestParam String optiond,
                                 @RequestParam String answer) {
        return questionService.updateQuestion(id, question, optiona, optionb, optionc, optiond, answer);
    }


}