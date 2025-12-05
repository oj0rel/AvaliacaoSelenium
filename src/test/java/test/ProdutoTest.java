package test;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.openqa.selenium.WebDriver;

import pageObject.BasePO;
import pageObject.LoginPO;
import pageObject.ProdutoPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ProdutoTest extends BaseTest {

	public static ProdutoPO produtoPage;
	
	@BeforeClass
    public static void prepararTestes() {
        produtoPage = new ProdutoPO(driver);

    }
	
	@Test
	public void TC006_DeveValidarCamposObrigatoriosEImpedirOCadastroQuandoAlgumCampoEstiverVazio () {
		produtoPage.fecharModalSeAberto();
        produtoPage.abrirModalCadastroPrimeiro();
		
		produtoPage.executarAcaoDeCadastrar("", "as", "as", "as", "asasas");
		
		String mensagem = produtoPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!", mensagem);
	}
	
	@Test
	public void TC008_DevePermitirCadastrarUmNovoProdutoComTodosOsCamposPreenchidosCorretamente () {

	    produtoPage.fecharModalSeAberto();
	    produtoPage.abrirModalCadastroSegundo();

	    produtoPage.executarAcaoDeCadastrar("as", "as", "as", "as", "12/12/1212");

	    String mensagem = produtoPage.obterMensagem();

	    assertEquals("", mensagem);

	    assertEquals("", produtoPage.inputCodigo.getAttribute("value"));
	    assertEquals("", produtoPage.inputNome.getAttribute("value"));
	    assertEquals("", produtoPage.inputQuantidade.getAttribute("value"));
	    assertEquals("", produtoPage.inputValor.getAttribute("value"));
	    assertEquals("", produtoPage.inputData.getAttribute("value"));
	}
	
	@Test
	public void TC009_DeveLimparCamposAposCadastroComSucesso() {

		produtoPage.fecharModalSeAberto();
	    produtoPage.abrirModalCadastroSegundo();

	    produtoPage.executarAcaoDeCadastrar("as", "as", "as", "as", "12/12/1212");

	    assertEquals("", produtoPage.inputCodigo.getAttribute("value"));
	    assertEquals("", produtoPage.inputNome.getAttribute("value"));
	    assertEquals("", produtoPage.inputQuantidade.getAttribute("value"));
	    assertEquals("", produtoPage.inputValor.getAttribute("value"));
	    assertEquals("", produtoPage.inputData.getAttribute("value"));
	}



}
