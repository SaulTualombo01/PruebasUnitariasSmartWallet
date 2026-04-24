import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartWalletTest {

    private SmartWallet wallet;

    // Inicialización antes de cada test
    @BeforeEach
    public void setUp() {
        wallet = new SmartWallet("Standard");
    }

    // 1. Happy Paths

    @Test
    public void testDepositHappyPath() {
        // Depósito válido menor a $100 (sin cashback)
        boolean result = wallet.deposit(50.0);

        assertTrue(result, "El depósito debería ser exitoso");
        assertEquals(50.0, wallet.getBalance(), "El saldo debería ser exactamente 50.0");
        assertEquals("Activa", wallet.getStatus(), "La cuenta debe estar Activa");
    }

    @Test
    public void testDepositWithCashbackHappyPath() {
        // Depósito válido mayor a $100 (aplica cashback del 1%)
        // 200 + (200 * 0.01) = 202
        boolean result = wallet.deposit(200.0);

        assertTrue(result, "El depósito con cashback debería ser exitoso");
        assertEquals(202.0, wallet.getBalance(), "El saldo debería incluir el 1% de cashback (202.0)");
    }

    @Test
    public void testWithdrawHappyPath() {
        // Retiro válido después de un depósito
        wallet.deposit(50.0);
        boolean result = wallet.withdraw(20.0);

        assertTrue(result, "El retiro debería ser exitoso");
        assertEquals(30.0, wallet.getBalance(), "El saldo restante debería ser 30.0");
    }

    // 2. Limites

    @Test
    public void testDepositExactly100Boundary() {
        // Depósito de exactamente $100 (NO aplica cashback, la regla dice "mayor a 100")
        boolean result = wallet.deposit(100.0);

        assertTrue(result);
        assertEquals(100.0, wallet.getBalance(), "El saldo debe ser 100.0 sin cashback agregado");
    }

    @Test
    public void testBalanceExactly5000Boundary() {
        // Llevamos la cuenta a exactamente $5,000
        // Depósito 1: $4,900 -> Cashback: $49 -> Saldo: $4,949
        assertTrue(wallet.deposit(4900.0));

        // Depósito 2: $51 -> Cashback: $0 (menor a 100) -> Saldo exacto: $5,000
        assertTrue(wallet.deposit(51.0), "Debería permitir llegar exactamente a 5000");
        assertEquals(5000.0, wallet.getBalance(), "El saldo debe ser exactamente el límite de 5000.0");

        // Intentar depositar 1 centavo más debería fallar
        boolean failResult = wallet.deposit(0.01);
        assertFalse(failResult, "No debería permitir sobrepasar el límite de 5000 para un usuario Standard");
    }

    // 3. Casos de error

    @Test
    public void testDepositNegativeAmountError() {
        // Intento de depositar un valor negativo
        boolean result = wallet.deposit(-50.0);

        assertFalse(result, "El depósito de monto negativo debe retornar false");
        assertEquals(0.0, wallet.getBalance(), "El saldo no debe verse afectado");
    }

    @Test
    public void testWithdrawNegativeAmountError() {
        // Intento de retirar un valor cero o negativo
        wallet.deposit(100.0);
        boolean result = wallet.withdraw(0.0);

        assertFalse(result, "El retiro de monto cero o negativo debe retornar false");
        assertEquals(100.0, wallet.getBalance(), "El saldo no debe verse afectado");
    }

    @Test
    public void testWithdrawInsufficientFundsError() {
        // Intento de retirar más del saldo disponible
        wallet.deposit(100.0); // Saldo actual: 100.0
        boolean result = wallet.withdraw(150.0);

        assertFalse(result, "El retiro mayor al saldo debe ser rechazado");
        assertEquals(100.0, wallet.getBalance(), "El saldo debe mantenerse intacto tras un retiro fallido");
    }

    // 7. Escenario de ahorro

    @Test
    public void testAntSaverHitsTheLimitWithMicroDeposits() {
        // Simulamos 100 días de depósitos pequeños.
        // 100 depósitos x $50.0 = $5,000 exactos (Sin activar jamás el cashback)

        for (int dia = 1; dia <= 100; dia++) {
            boolean success = wallet.deposit(50.0);
            assertTrue(success, "El depósito del día " + dia + " falló inesperadamente.");
        }

        // Verificamos que el usuario logró llegar a su meta de la forma difícil
        assertEquals(5000.0, wallet.getBalance(), "El saldo tras 100 días de ahorro debe ser exactamente 5,000.0");

        // ¡Llega el día 101! El usuario intenta meter $50 más por pura costumbre.
        boolean extraDeposit = wallet.deposit(50.0);

        // El sistema debe detenerlo amablemente porque su cuenta Standard ya está llena
        assertFalse(extraDeposit, "El depósito 101 debe rebotar; la cuenta Standard no soporta más de $5,000.");

        // Verificamos que esos últimos $50 nunca entraron a la cuenta
        assertEquals(5000.0, wallet.getBalance(), "El saldo debe mantenerse en 5,000 tras el intento fallido del día 101.");
    }
}