package org.jsp.bms;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {
	@Autowired
	BookRepository br;
	
	
	@RequestMapping("/savebook")
	public Book savebook(@RequestBody Book b) {
		return br.save(b);
		
	}
	
	@RequestMapping("/findallbooks")
	public List<Book> findAllBooks(){
		  
		List<Book> all = br.findAll();
		
		return all;
		
	}
	
	@RequestMapping("/deletebook")
	public String deleteBook(@RequestParam int id) {
		
		br.deleteById(id);
		
		return "Book Deleted successfully";
		
	}
	
	@RequestMapping("/findbyid")
	public Book findById(@RequestParam int id) {
		Book book=br.findById(id).get();
		return book;
	}
	
	

}
