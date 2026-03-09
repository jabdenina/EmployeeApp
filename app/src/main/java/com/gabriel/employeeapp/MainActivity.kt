package com.gabriel.employeeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gabriel.employeeapp.data.model.Person
import com.gabriel.employeeapp.ui.theme.EmployeeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EmployeeAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PersonScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PersonScreen(viewModel: PersonViewModel = viewModel(), modifier: Modifier = Modifier) {
    val people by viewModel.people.collectAsState()
    var showCreate by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Person?>(null) }

    Box(modifier = modifier.fillMaxSize()) {
        if (people.isEmpty()) {
            LoadingScreen()
        } else {
            PersonList(people = people, onClick = { p -> editing = p; viewModel.select(p) })
        }

        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(onClick = { showCreate = true }, modifier = Modifier.padding(16.dp)) {
                    Text("Create")
                }
            }
        }
    }

    if (showCreate) {
        PersonForm(onSubmit = { name, desc ->
            // create with dummy id 0 (backend will assign id)
            viewModel.create(Person(0, name, desc, "")) { showCreate = false }
        }, onCancel = { showCreate = false })
    }

    editing?.let { person ->
        PersonDetail(person = person, onClose = { editing = null }, onDelete = {
            viewModel.delete(person.id) { editing = null }
        }, onUpdate = { name, desc ->
            viewModel.update(person.id, Person(person.id, name, desc, person.image)) { editing = null }
        })
    }
}

        @Composable
        fun PersonList(people: List<Person>, onClick: (Person) -> Unit) {
            LazyColumn {
                items(people) { person ->
                    PersonItem(person = person, onClick = { onClick(person) })
                }
            }
        }

        @Composable
        fun PersonItem(person: Person, onClick: () -> Unit) {
            Row(modifier = Modifier
                .padding(16.dp)
                .clickable { onClick() }) {
                Image(
                    painter = painterResource(R.drawable.leo),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(text = person.name, style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = person.description, maxLines = 1, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        @Composable
        fun PersonDetail(person: Person, onClose: () -> Unit, onDelete: () -> Unit, onUpdate: (String, String) -> Unit) {
            var name by remember { mutableStateOf(person.name) }
            var desc by remember { mutableStateOf(person.description) }

            AlertDialog(
                onDismissRequest = onClose,
                title = { Text("Details") },
                text = {
                    Column {
                        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
                        OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") })
                    }
                },
                confirmButton = {
                    TextButton(onClick = { onUpdate(name, desc) }) { Text("Update") }
                },
                dismissButton = {
                    Row {
                        TextButton(onClick = onDelete) { Text("Delete") }
                        TextButton(onClick = onClose) { Text("Close") }
                    }
                }
            )
        }

        @Composable
        fun PersonForm(onSubmit: (String, String) -> Unit, onCancel: () -> Unit) {
            var name by remember { mutableStateOf("") }
            var desc by remember { mutableStateOf("") }

            AlertDialog(
                onDismissRequest = onCancel,
                title = { Text("Create Person") },
                text = {
                    Column {
                        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
                        OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") })
                    }
                },
                confirmButton = {
                    TextButton(onClick = { onSubmit(name, desc) }) { Text("Create") }
                },
                dismissButton = {
                    TextButton(onClick = onCancel) { Text("Cancel") }
                }
            )
        }

        @Composable
        fun LoadingScreen() {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("Loading...")
            }
        }
