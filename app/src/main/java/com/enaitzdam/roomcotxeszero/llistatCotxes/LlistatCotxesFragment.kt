package com.enaitzdam.roomcotxeszero.llistatCotxes

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.enaitzdam.roomcotxeszero.R
import com.enaitzdam.roomcotxeszero.databinding.FragmentLlistatCotxesBinding

class LlistatCotxesFragment : Fragment() {

    private lateinit var binding: FragmentLlistatCotxesBinding
    private lateinit var llistarViewModel: llistarCotxesViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_llistat_cotxes, container, false
        )

        llistarViewModel = ViewModelProvider(this).get(llistarCotxesViewModel::class.java)
        binding.recyclerViewCotxes.layoutManager = LinearLayoutManager(requireContext())

        // Inicialitzem les dades
        llistarViewModel.llistar_cotxes(requireContext())
        llistarViewModel.llistar_tractors(requireContext())

        // Observem els cotxes (només actualitza la vista si el RadioButton de Cotxes està marcat)
        llistarViewModel.llistat_cotxes?.observe(viewLifecycleOwner) { cotxesLlistat ->
            if (binding.radioButtonCotxes.isChecked) {
                binding.recyclerViewCotxes.adapter = CotxesAdapter(cotxesLlistat)
            }
        }

        // Observem els tractors (només actualitza la vista si el RadioButton de Tractors està marcat)
        llistarViewModel.llistat_tractors?.observe(viewLifecycleOwner) { tractorsLlistat ->
            if (binding.radioButtonTractors.isChecked) {
                binding.recyclerViewCotxes.adapter = TractorsAdapter(tractorsLlistat)
            }
        }

        // Canviem l'adapter en funció de l'opció seleccionada al RadioGroup
        binding.radioGroupTipus.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.radioButtonCotxes -> {
                    val llista = llistarViewModel.llistat_cotxes?.value ?: emptyList()
                    binding.recyclerViewCotxes.adapter = CotxesAdapter(llista)
                }
                R.id.radioButtonTractors -> {
                    val llista = llistarViewModel.llistat_tractors?.value ?: emptyList()
                    binding.recyclerViewCotxes.adapter = TractorsAdapter(llista)
                }
            }
        }

        binding.buttonTornar.setOnClickListener {
            findNavController().navigate(R.id.action_llistatCotxesFragment_to_afegirCotxeFragment)
        }

        return binding.root
    }
}