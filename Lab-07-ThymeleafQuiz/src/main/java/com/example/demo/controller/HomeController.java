package com.example.demo.controller;

import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Greeting;
import com.example.demo.model.MyString;
import com.example.demo.model.GetQuestion;
import com.example.demo.model.Count;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.model.questions.*;

@SessionAttributes({"count", "myString"})

@Controller 
public class HomeController { 

	@GetMapping("/") 
	public String home() { 
		return "home";  // for home.html 
	}

	@GetMapping({"/get_question", "/get-question"})
	public String questionForm(Model model) {
		Count count = model.containsAttribute("count") ? (Count) model.getAttribute("count") : new Count();
		count.count = count.count + 1;		
		
		MyString myStringObject = model.containsAttribute("myString") ? (MyString) model.getAttribute("myString") : new MyString();
		GetQuestion getQuestion = new GetQuestion();
		myStringObject.setMyString(getQuestion.nextQuestion(count.getCount()).getQuestion());
		model.addAttribute("count", count);
		model.addAttribute("myString", myStringObject );

		return "question";
	}

	@PostMapping({"/get_question", "/get-question"})
	public String questionFormPOST(	@ModelAttribute("count") Count count, 
									@ModelAttribute("myString") MyString myStringObject, 
									@RequestParam String answer, 
									Model model) {		
		GetQuestion getQuestion = new GetQuestion();
		QuestionTrueFalse qtf = getQuestion.nextQuestion(count.count);
		Boolean answerBool = Boolean.valueOf(answer);
		boolean isCorrect = answerBool.equals(qtf.getAnswer());
		count.recordAnswer(isCorrect);		
		model.addAttribute("count", count);
		model.addAttribute("lastCorrect", isCorrect);

		count.count = count.count +1;
		myStringObject.setMyString(getQuestion.nextQuestion(count.count).getQuestion());
		model.addAttribute("myString", myStringObject );
		return "question";
	}
	@GetMapping("/result")
	public String result(Model model){
		if (!model.containsAttribute("count")){
			model.addAttribute("count", new Count());
		}
		return "result";
	}

}
