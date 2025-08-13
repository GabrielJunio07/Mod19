package brcomgabrieljn.dominio;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

// Annotation personalizada para definir nome de tabela
@Retention(RetentionPolicy.RUNTIME) // Disponível em tempo de execução
@Target(ElementType.TYPE) // Só pode ser usada em classes
public @interface Tabela {
    String nome();
}

