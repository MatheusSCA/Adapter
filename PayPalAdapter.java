class PayPalAdapter implements Pagamento {
    private PayPal paypal;
    
    public PayPalAdapter(String email) {
        this.paypal = new PayPal(email);
    }
    
    @Override
    public void pagar(double valor) {
        paypal.enviarPagamento(valor);
    }
}