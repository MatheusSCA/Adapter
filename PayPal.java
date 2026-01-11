class PayPal {
    private String email;
    
    public PayPal(String email) {
        this.email = email;
    }
    
    void enviarPagamento(double valor) {
        System.out.println("PayPal: R$" + valor + " enviado para " + this.email);
    }
}