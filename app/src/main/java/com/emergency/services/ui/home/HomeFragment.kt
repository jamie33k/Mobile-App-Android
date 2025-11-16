package com.emergency.services.ui.home

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.emergency.services.databinding.FragmentHomeBinding
import com.emergency.services.ui.adapter.EmergencyServiceAdapter
import com.emergency.services.ui.viewmodel.MainViewModel
import com.emergency.services.data.model.EmergencyService

class HomeFragment : Fragment() {
    
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: EmergencyServiceAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupClickListeners()
        setupCategorySpinner()
        observeViewModel()
        
        viewModel.loadEmergencyServices()
    }
    
    private fun setupRecyclerView() {
        adapter = EmergencyServiceAdapter { service ->
            showServiceDetails(service)
        }
        binding.recyclerViewServices.adapter = adapter
        binding.recyclerViewServices.layoutManager = LinearLayoutManager(requireContext())
    }
    
    private fun setupClickListeners() {
        binding.fabEmergency.setOnClickListener {
            makeEmergencyCall()
        }
    }
    
    private fun setupCategorySpinner() {
        val categories = arrayOf("All Categories", "Hospital", "Police", "Fire", "Pharmacy")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategories.adapter = adapter
        
        binding.spinnerCategories.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val category = if (position > 0) categories[position] else null
                viewModel.loadEmergencyServices(category)
            }
            
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }
    
    private fun observeViewModel() {
        viewModel.services.observe(viewLifecycleOwner) { services ->
            adapter.submitList(services)
            binding.tvEmpty.visibility = if (services.isEmpty()) View.VISIBLE else View.GONE
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }
    
    private fun showServiceDetails(service: EmergencyService) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${service.phone}"))
        startActivity(intent)
    }
    
    private fun makeEmergencyCall() {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:911"))
        startActivity(intent)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}