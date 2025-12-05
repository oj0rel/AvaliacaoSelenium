package pageObject;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProdutoPO extends BasePO {

	public ProdutoPO(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "codigo")
	public WebElement inputCodigo;
	
	@FindBy(id = "nome")
	public WebElement inputNome;
	
	@FindBy(id = "quantidade")
	public WebElement inputQuantidade;
	
	@FindBy(id = "valor")
	public WebElement inputValor;
	
	@FindBy(id = "data")
	public WebElement inputData;
	
	@FindBy(id = "btn-salvar")
	public WebElement buttonSalvar;
	
	@FindBy(id = "btn-sair")
	public WebElement buttonSair;
	
	@FindBy(id = "btn-adicionar")
	public WebElement buttonAdicionar;
	
	@FindBy(id = "cadastro-produto")
	public WebElement modalCadastro;
	
	@FindBy(css = "#mensagem")
	public WebElement spanMensagem;
	
	public String obterMensagem() {
		return this.spanMensagem.getText();
	}
	
	public void escrever(WebElement input, String texto) {
		input.clear();
		input.sendKeys(texto + Keys.TAB);
	}
	
	public String obterTituloPagina() {
		return driver.getTitle();
	}
	
	public void abrirModalCadastroPrimeiro() {
	    WebDriverWait wait = new WebDriverWait(driver, 3);

	    wait.until(ExpectedConditions.elementToBeClickable(buttonAdicionar));
	    buttonAdicionar.click();
	    
	    wait.until(ExpectedConditions.elementToBeClickable(buttonAdicionar));
	    buttonAdicionar.click();
	}
	
	public void abrirModalCadastroSegundo() {

	    esperarModalFechar();

	    WebDriverWait wait = new WebDriverWait(driver, 3);
	    wait.until(ExpectedConditions.elementToBeClickable(buttonAdicionar));

	    buttonAdicionar.click();

	    wait.until(ExpectedConditions.visibilityOf(modalCadastro));
	}
	
	public void executarAcaoDeCadastrar(String codigo, String nome, String quantidade, String valor, String data) {
	    
		escrever(inputCodigo, codigo);
		escrever(inputNome, nome);
		escrever(inputQuantidade, quantidade);
		escrever(inputValor, valor);
		escrever(inputData, data);
		
		buttonSalvar.click();

	}
	
	public void executarAcaoDeSair() {
		buttonSair.click();
	}
	
	public void fecharModalSeAberto() {
	    try {
	        if (modalCadastro.isDisplayed()) {

	            buttonSair.click();
	            buttonSair.click();

	            WebDriverWait wait = new WebDriverWait(driver, 3);
	            wait.until(ExpectedConditions.invisibilityOf(modalCadastro));
	        }
	    } catch (Exception e) {
	    }
	}

	public void esperarModalFechar() {
	    WebDriverWait wait = new WebDriverWait(driver, 3);
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("cadastro-produto")));
	}

	
}
