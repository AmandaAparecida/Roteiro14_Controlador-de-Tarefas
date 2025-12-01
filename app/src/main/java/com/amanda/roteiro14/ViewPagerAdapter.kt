package com.amanda.roteiro14
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
// Herda de FragmentStateAdapter para gerenciar fragmentos
class ViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    // Quantidade total de abas
    override fun getItemCount(): Int = 2
    // Retorna o Fragmento correto para cada posição
    override fun createFragment(position: Int): Fragment {
        return when(position){
            0 -> CadastroFragment() // Aba 1: Cadastro
            1 -> Listafragment() // Aba 2: Lista
            else -> CadastroFragment() // Fallback
        }
    }
}