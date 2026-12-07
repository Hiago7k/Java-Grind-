package Exceptions;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;

public class ExceptionTest01 {
    static void main() {
        criarNovoArquivo();
    }

    private static void criarNovoArquivo(){
        File  file = new File("Arquivo\\teste.txt");
        try{
            boolean criado = file.createNewFile(); // morre aqui e pula pro catch
            System.out.printf("Arquivo criado %s", criado);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
