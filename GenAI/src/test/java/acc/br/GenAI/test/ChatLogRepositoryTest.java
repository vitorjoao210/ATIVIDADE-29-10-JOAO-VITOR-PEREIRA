package acc.br.GenAI.test; //

import acc.br.GenAI.model.ChatLog;
import acc.br.GenAI.repository.ChatLogRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class ChatLogRepositoryTest {

    /**
     * Ele é usado para manipular entidades diretamente no banco de dados
     * dentro de um ambiente de teste.
     */
    @Autowired
    private TestEntityManager entityManager;

    /**
     * Injeta o repositório real que queremos testar.
     * O @DataJpaTest garante que esta é uma instância funcional
     * conectada ao banco H2 em memória.
     */
    @Autowired
    private ChatLogRepository chatLogRepository;

    @Test
    public void deveSalvarECarregarChatLog() {
        // Cria um objeto de entidade com dados de exemplo.
        ChatLog log = new ChatLog("Qual a capital do Brasil?", "Brasília.");

        // Usa o TestEntityManager para salvar a entidade no banco H2.
        // .persistAndFlush() força o "save" (persist) e a sincronização
        // imediata com o banco (flush), o que é útil para testes.
        // Isso também atualiza nosso objeto 'log' com o ID gerado pelo banco.
        log = entityManager.persistAndFlush(log);

        // Agora, usamos o NOSSO repositório (o alvo do teste) para
        // tentar encontrar o registro que acabamos de salvar, usando o ID.
        // .orElse(null) é usado para extrair o objeto do "Optional" retornado.
        ChatLog logEncontrado = chatLogRepository.findById(log.getId()).orElse(null);


        // Verificação 1: O objeto encontrado não pode ser nulo.
        // Isso prova que o findById() funcionou.
        assertThat(logEncontrado).isNotNull();

        // Verificação 2: O prompt salvo no banco é igual ao prompt original?
        // Isso prova que os dados foram salvos e lidos corretamente.
        assertThat(logEncontrado.getPrompt()).isEqualTo("Qual a capital do Brasil?");
    }
}