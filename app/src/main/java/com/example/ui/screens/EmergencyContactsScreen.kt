package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ContactEntity
import com.example.ui.theme.SeniorCallGreen
import com.example.ui.theme.SeniorNavy
import com.example.ui.theme.SeniorPrimaryOrange
import com.example.ui.theme.SeniorSOSRed

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencyContactsScreen(
    contacts: List<ContactEntity>,
    onBack: () -> Unit,
    onAddContact: (String, String, String, Boolean) -> Unit,
    onDeleteContact: (ContactEntity) -> Unit,
    onSpeak: (String) -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    if (showAddDialog) {
        AddContactDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { name, phone, rel, isPrimary ->
                onAddContact(name, phone, rel, isPrimary)
                showAddDialog = false
            },
            onSpeak = onSpeak
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "इमरजेंसी संपर्क (Emergency Contacts)",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onSpeak("पीछे जाएं")
                            onBack()
                        },
                        modifier = Modifier.testTag("contacts_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            onSpeak("नया संपर्क जोड़ें")
                            showAddDialog = true
                        },
                        modifier = Modifier.testTag("add_contact_top_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Contact",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SeniorNavy)
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    onSpeak("नया संपर्क जोड़ें")
                    showAddDialog = true
                },
                icon = { Icon(Icons.Default.Add, contentDescription = null, tint = Color.White) },
                text = { Text("नया जोड़ें", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White) },
                containerColor = SeniorPrimaryOrange,
                modifier = Modifier.testTag("add_contact_fab")
            )
        },
        containerColor = Color(0xFFF4F6F8)
    ) { paddingValues ->
        LazyColumn(
            contentPadding = PaddingValues(top = 16.dp, bottom = 80.dp, start = 16.dp, end = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(contacts) { contact ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_item_${contact.id}")
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .background(SeniorNavy.copy(alpha = 0.1f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        tint = SeniorNavy,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = contact.name,
                                            fontSize = 22.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = SeniorNavy
                                        )
                                        if (contact.isPrimaryEmergency) {
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Icon(
                                                imageVector = Icons.Default.Star,
                                                contentDescription = "Primary SOS Contact",
                                                tint = SeniorPrimaryOrange,
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = "${contact.relationship} • ${contact.phone}",
                                        fontSize = 16.sp,
                                        color = Color.DarkGray
                                    )
                                }
                            }

                            IconButton(
                                onClick = { onDeleteContact(contact) },
                                modifier = Modifier.testTag("delete_contact_${contact.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete contact",
                                    tint = Color.Gray
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Actions: Call & SMS
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = {
                                    onSpeak("${contact.name} को फोन मिलाया जा रहा है")
                                    val intent = Intent(Intent.ACTION_CALL, Uri.parse("tel:${contact.phone}")).apply {
                                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    }
                                    try {
                                        context.startActivity(intent)
                                    } catch (e: Exception) {
                                        val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contact.phone}")).apply {
                                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        }
                                        context.startActivity(dial)
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SeniorCallGreen),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(54.dp)
                                    .testTag("call_contact_${contact.id}")
                            ) {
                                Icon(Icons.Default.Call, contentDescription = null, tint = Color.White)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("कॉल (Call)", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }

                            OutlinedButton(
                                onClick = {
                                    onSpeak("${contact.name} को मैसेज भेजें")
                                    val smsIntent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:${contact.phone}")).apply {
                                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    }
                                    context.startActivity(smsIntent)
                                },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(54.dp)
                                    .testTag("sms_contact_${contact.id}")
                            ) {
                                Icon(Icons.Default.Sms, contentDescription = null, tint = SeniorNavy)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("SMS", fontSize = 18.sp, color = SeniorNavy)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AddContactDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, Boolean) -> Unit,
    onSpeak: (String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var relationship by remember { mutableStateOf("") }
    var isPrimary by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("नया इमरजेंसी संपर्क (Add Contact)", fontSize = 20.sp, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("नाम (Name)") },
                    modifier = Modifier.fillMaxWidth().testTag("add_contact_name_input")
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("फोन नंबर (Phone Number)") },
                    modifier = Modifier.fillMaxWidth().testTag("add_contact_phone_input")
                )
                OutlinedTextField(
                    value = relationship,
                    onValueChange = { relationship = it },
                    label = { Text("रिश्ता (e.g. Son, Daughter, Doctor)") },
                    modifier = Modifier.fillMaxWidth().testTag("add_contact_rel_input")
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = isPrimary,
                        onCheckedChange = { isPrimary = it },
                        modifier = Modifier.testTag("add_contact_primary_checkbox")
                    )
                    Text("मुख्य इमरजेंसी कांटेक्ट बनाएँ (Primary SOS)", fontSize = 16.sp)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isNotBlank() && phone.isNotBlank()) {
                        onSpeak("संपर्क सहेजा गया")
                        onConfirm(name, phone, if (relationship.isBlank()) "Family" else relationship, isPrimary)
                    }
                },
                modifier = Modifier.testTag("confirm_add_contact_button")
            ) {
                Text("सेव करें (Save)")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("रद्द करें") }
        }
    )
}
