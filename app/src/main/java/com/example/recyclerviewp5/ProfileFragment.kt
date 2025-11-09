package com.example.recyclerviewp5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewUser)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val users = listOf(
            User(nama = "Mirza", nim = "24.12.3132"),
            User(nama = "Lazuardy", nim = "42.31.2313"),
            User(nama = "Michael", nim = "2313.21.42"),
            User(nama = "Lozano", nim = "3132.12.24"),
            User(nama = "Fahmi", nim = "23.12.2978"),
            User(nama = "Yujin", nim = "23.12.2978"),
            User(nama = "Chaewon", nim = "23.12.2980"),
            User(nama = "Kazuha", nim = "23.12.2889"),
            User(nama = "Seohyunn", nim = "23.12.2877"),
            User(nama = "Young", nim = "16.77.8899"),
            User(nama = "Patricia", nim = "17.88.9900"),
            User(nama = "Haaland", nim = "18.99.0011"),
            User(nama = "Clara", nim = "19.00.1122"),
            User(nama = "Ruiz", nim = "20.11.2233"),
            User(nama = "Isyaa", nim = "21.22.3344"),
            User(nama = "Daniel", nim = "22.33.4455"),
            User(nama = "Alex", nim = "23.44.5566"),
            User(nama = "Feian", nim = "24.55.6677"),
            User(nama = "Bella", nim = "25.66.7788"),
            User(nama = "Ricky", nim = "26.77.8899"),
            User(nama = "Leona", nim = "27.88.9900"),
            User(nama = "Haaland", nim = "18.99.0011"),
            User(nama = "Fixaye", nim = "28.99.0011"),
            User(nama = "Michelle", nim = "29.00.1122"),
            User(nama = "Alexandra", nim = "29.00.1122"),
            User(nama = "Hendrick", nim = "30.11.2233"),
            User(nama = "Silvia", nim = "31.22.3344"),
            User(nama = "Romanov", nim = "32.33.4455"),
            User(nama = "Tio", nim = "33.44.5566"),
            User(nama = "Karinja", nim = "34.55.6677"),
            User(nama = "Gabriel", nim = "35.66.7788"),
            User(nama = "Viola", nim = "36.77.8899"),
            User(nama = "Dicky", nim = "37.88.9900"),
            User(nama = "Rose", nim = "38.99.0011"),
            User(nama = "Imanuel", nim = "39.00.1122"),
            User(nama = "Nina", nim = "40.11.2233"),
            User(nama = "Antonio", nim = "41.22.3344")
        )

        recyclerView.adapter = UserAdapter(users)
    }
}
