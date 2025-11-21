package utez.edu.mx.server.controller;

import java.util.Collections;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/button")
@CrossOrigin(origins = "*")
public class ButtonController {

	@GetMapping
	public ResponseEntity<Map<String, String>> click() {
		System.out.println("funcionando");
		return ResponseEntity.ok(Collections.singletonMap("message", "funcionando"));
	}
}
