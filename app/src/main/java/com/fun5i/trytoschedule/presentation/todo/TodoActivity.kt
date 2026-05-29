package com.fun5i.trytoschedule.presentation.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.fun5i.trytoschedule.core.utils.Logger

class TodoActivity : ComponentActivity() {
    private lateinit var viewModel: TodoViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Logger.i("TodoActivity created with Compose")

        viewModel = ViewModelProvider(this).get(TodoViewModel::class.java)

        setContent {
            TodoScreen(viewModel)
        }
    }
}
