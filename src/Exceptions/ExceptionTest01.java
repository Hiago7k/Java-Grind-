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
            boolean criado = file.createNewFile();
            System.out.printf("Arquivo criado %s", criado);
        }catch (IOException e){
            // O programa não vai parar de funcionar
            // por que fizemos uma tratativa
            // evitar colocar lógica de negócio no catch
            e.printStackTrace();
        }
    }
}
