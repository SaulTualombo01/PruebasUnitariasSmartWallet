public class SmartWallet {
    private double balance;
    private String userType;
    private String status; // Puede ser "Activa" o "Inactiva"

    // Constructor
    public SmartWallet(String userType) {
        this.balance = 0.0;
        this.userType = userType;
        this.status = "Activa";
    }

    /**
     * Método para depositar dinero en la billetera.
     */
    public boolean deposit(double amount) {
        // Regla 1: El monto debe ser mayor a 0
        if (amount <= 0) {
            System.out.println("Error: El monto a depositar debe ser mayor a 0.");
            return false;
        }

        // Regla 3: Cashback del 1% si el monto es mayor a $100
        double cashback = 0.0;
        if (amount > 100) {
            cashback = amount * 0.01;
        }

        double totalDeposit = amount + cashback;

        // Regla 2: Límite de $5,000 para usuarios "Standard"
        if ("Standard".equalsIgnoreCase(this.userType)) {
            if (this.balance + totalDeposit > 5000.0) {
                System.out.println("Error: El usuario Standard no puede superar los $5,000 de saldo.");
                return false;
            }
        }

        // Si pasa todas las validaciones, se suma al saldo
        this.balance += totalDeposit;

        // Si la cuenta estaba inactiva y recibe fondos, se vuelve a activar
        if ("Inactiva".equals(this.status)) {
            this.status = "Activa";
        }

        return true;
    }

    /**
     * Método para retirar dinero de la billetera.
     */
    public boolean withdraw(double amount) {
        // Regla 1: No se pueden retirar montos negativos o cero
        if (amount <= 0) {
            System.out.println("Error: El monto a retirar debe ser mayor a 0.");
            return false;
        }

        // Regla 2: No se puede retirar más de lo que hay en el saldo
        if (amount > this.balance) {
            System.out.println("Error: Fondos insuficientes.");
            return false;
        }

        // Se descuenta el monto del saldo
        this.balance -= amount;

        // Regla 3: Si el saldo queda en exactamente 0, la cuenta se marca como "Inactiva"
        if (this.balance == 0.0) {
            this.status = "Inactiva";
        }

        return true;
    }

    // Getters para verificar el estado
    public double getBalance() {
        return balance;
    }

    public String getStatus() {
        return status;
    }

    public String getUserType() {
        return userType;
    }
}