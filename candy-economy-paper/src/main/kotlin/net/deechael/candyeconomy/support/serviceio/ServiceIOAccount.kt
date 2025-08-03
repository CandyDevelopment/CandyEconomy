package net.deechael.candyeconomy.support.serviceio

import net.thenextlvl.service.api.economy.Account
import org.bukkit.World
import java.math.BigDecimal
import java.util.Optional
import java.util.UUID

class ServiceIOAccount : Account {

    override fun deposit(amount: Number): BigDecimal {
        TODO("Not yet implemented")
    }

    override fun getBalance(): BigDecimal {
        TODO("Not yet implemented")
    }

    override fun withdraw(amount: Number): BigDecimal {
        TODO("Not yet implemented")
    }

    override fun getWorld(): Optional<World> {
        TODO("Not yet implemented")
    }

    override fun getOwner(): UUID {
        TODO("Not yet implemented")
    }

    override fun setBalance(balance: Number) {
        TODO("Not yet implemented")
    }

}