package com.example.quiz1.service.impl;

import com.example.quiz1.mapper.QuestionMapper;
import com.example.quiz1.model.Result;
import com.example.quiz1.model.question.*;
import com.example.quiz1.service.QuestionService;
import com.example.quiz1.utils.Tools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionMapper questionMapper;

    @Override
    public int insertQuestion(QSBean qsBean){

        String ans = qsBean.getAnswer();
        if (!List.of("a", "b", "c", "d").contains(ans.toLowerCase())) {
            throw new IllegalArgumentException("Answer must be one of: a, b, c, or d");
        }

        Question q = new Question();
        q.setQuestionText(qsBean.getQuestion());

        q.setAnswer1Text(qsBean.getOptiona());
        q.setAnswer1Correct("a".equalsIgnoreCase(ans));

        q.setAnswer2Text(qsBean.getOptionb());
        q.setAnswer2Correct("b".equalsIgnoreCase(ans));

        q.setAnswer3Text(qsBean.getOptionc());
        q.setAnswer3Correct("c".equalsIgnoreCase(ans));

        q.setAnswer4Text(qsBean.getOptiond());
        q.setAnswer4Correct("d".equalsIgnoreCase(ans));

        q.setIsDelete(0);
        q.setCreateTime(new Date());
        q.setUpdateTime(new Date());

        int result = questionMapper.insertQuestion(q);
        return result;
    }
    public boolean delQuestion(Integer id){
        int result = questionMapper.delQuestionById(id);
        return result>0;
    }

    public List<QSBeanOut> getQuestions(){
        //获取question list;
        List<Question> questionList = questionMapper.getQuestions();
        //将question list转化为QSBeanOut;
        List<QSBeanOut> qsBeanOutList = Tools.convertToQSBeanList(questionList);
        return qsBeanOutList;
    }

    public QSBeanPage page(Integer page, Integer pageSize){
        //获取总的记录数；
        Integer total=questionMapper.count();

        //获取分页查询结果列表；
        Integer start = (page-1)*pageSize;
        List<Question> questionList=questionMapper.page(start, pageSize);

        //将questionList转化为QSBeanOutManage
        //to be done;
        List<QSBeanOutManage> qsBeanOutManageList = Tools.convertToQSBeanManageList(questionList);

        //封装PageBean对象；
        QSBeanPage qsBeanPage = new QSBeanPage();
        qsBeanPage.setTotal(total);
        qsBeanPage.setQsBeanList(qsBeanOutManageList);

        return qsBeanPage;
    }

    public  List<QSBeanOutManage> findByName(String keyword){
        List<Question> questionList=questionMapper.findByName(keyword);

        List<QSBeanOutManage>qsBeanOutManageList = Tools.convertToQSBeanManageList(questionList);
        return qsBeanOutManageList;
    }

    // QuestionServiceImpl.java
    // QuestionServiceImpl.java - 修改updateQuestion方法
    @Override
    public Result updateQuestion(Long id, String question, String optiona, String optionb, String optionc, String optiond, String answer) {
        try {
            // 查找原问题
            Question existingQuestion = questionMapper.findById(id);
            if (existingQuestion == null || existingQuestion.getIsDelete() == 1) {
                return Result.error("题目不存在或已被删除");
            }

            // 更新问题信息
            existingQuestion.setQuestionText(question);
            existingQuestion.setAnswer1Text(optiona);
            existingQuestion.setAnswer2Text(optionb);
            existingQuestion.setAnswer3Text(optionc);
            existingQuestion.setAnswer4Text(optiond);

            // 关键修改：根据字母answer（A/B/C/D）设置正确答案
            // 注意：answer应该是字母，不是选项内容
            existingQuestion.setAnswer1Correct("A".equalsIgnoreCase(answer));
            existingQuestion.setAnswer2Correct("B".equalsIgnoreCase(answer));
            existingQuestion.setAnswer3Correct("C".equalsIgnoreCase(answer));
            existingQuestion.setAnswer4Correct("D".equalsIgnoreCase(answer));

            existingQuestion.setUpdateTime(new Date());

            int result = questionMapper.updateQuestion(existingQuestion);
            if (result > 0) {
                return Result.success("题目更新成功");
            } else {
                return Result.error("题目更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("更新过程中出现错误");
        }
    }
}
