package com.example.midtronicsandroideval

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.midtronicsandroideval.viewmodel.CountryViewModel


class CountryDetailFragment : Fragment() {

    val countryViewModel: CountryViewModel by activityViewModels()

    var nameView: TextView? = null
    var capitalView: TextView? = null
    var populationView: TextView? = null
    var areaView: TextView? = null
    var regionView: TextView? = null
    var subregionView: TextView? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_country_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        nameView = view.findViewById(R.id.country_detail_name)
        capitalView = view.findViewById(R.id.country_detail_capital)
        populationView = view.findViewById(R.id.country_detail_population)
        areaView = view.findViewById(R.id.country_detail_area)
        regionView = view.findViewById(R.id.country_detail_region)
        subregionView = view.findViewById(R.id.country_detail_subregion)

        val countryDetail = countryViewModel.countryDetail
        nameView?.text = countryDetail.value?.name
        capitalView?.text = countryDetail.value?.capital
        populationView?.text = countryDetail.value?.population
        areaView?.text = countryDetail.value?.area
        regionView?.text = countryDetail.value?.region
        subregionView?.text = countryDetail.value?.subregion
    }
}