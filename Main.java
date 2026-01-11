public class Main {
    public static void main(String[] args) {
        Pagamento pagamento = new PayPalAdapter("cliente@email.com");
        pagamento.pagar(99.90);
    }
}