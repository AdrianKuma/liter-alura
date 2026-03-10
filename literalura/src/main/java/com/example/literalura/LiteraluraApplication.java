package com.example.literalura;

import com.example.literalura.principal.principal;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;



@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner{

    @Autowired
    private principal principal;
	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

    @Override
    public  void run(String ... args) throws Exception{
        principal.muestraElMenu();
    }

}
