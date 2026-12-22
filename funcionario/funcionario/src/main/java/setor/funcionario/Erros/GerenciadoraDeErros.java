package setor.funcionario.Erros;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GerenciadoraDeErros {

    @ExceptionHandler(NaoEcontrado.class)
    public ResponseEntity<String> error(NaoEcontrado e){

        String mensagem = e.getMessage();

        return ResponseEntity.badRequest().body(mensagem);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> errordevalidacao(MethodArgumentNotValidException e){

        String mensagem = e.getBindingResult().getFieldError().getDefaultMessage();

        return ResponseEntity.badRequest().body(mensagem);
    }


}
