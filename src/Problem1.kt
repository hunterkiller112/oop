class BankAccount(val accountID: String, var balance: Double) {
    constructor() : this("", 0.0)

    fun deposit(amount: Double) {
        balance += amount
        println("Deposited $amount -> New balance: $balance")
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance -= amount
            println("Withdraw $amount -> New balance: $balance")
        } else {
            println("Error: Insufficient balance to withdraw $amount")
        }
    }
}

fun main() {
    val account = BankAccount("ACC-101", 1000.0)
    println("Account ${account.accountID} created with balance: ${account.balance}")
    account.deposit(500.0)
    account.withdraw(400.0)
    account.withdraw(2000.0)
}
