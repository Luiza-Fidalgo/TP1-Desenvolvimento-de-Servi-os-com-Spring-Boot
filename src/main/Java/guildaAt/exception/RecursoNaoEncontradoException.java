package guildaAt.exception;

public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException() {
        super("O recurso solicitado não foi encontrado nos arquivos da Guilda.");
    }
}