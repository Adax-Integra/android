package com.example.adaxintegra.presentation.views.screens.records

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.adaxintegra.presentation.views.designsystem.atoms.AppIcons
import com.example.adaxintegra.presentation.views.designsystem.molecules.RecordMenuOptionCard
import com.example.adaxintegra.presentation.views.designsystem.organisms.MenuOptionCard
import com.example.adaxintegra.ui.theme.AdaxIntegraTheme

@Suppress("ktlint:standard:function-naming")
@Composable
fun RecordsMenuScreen(
    onAllCasesClick: () -> Unit,
    onAllRecordsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onMyCasesCLick: () -> Unit = {},
    onExternalUsersClick: (() -> Unit)? = null,
    onDeleteAccountsClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        Text(
            text = "Expedientes",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )

        Text(
            text = "Consulta toda tu información aquí",
            style = MaterialTheme.typography.bodyMedium,
        )

        MenuOptionCard(
            title = "Expedientes",
            subtitle = "Consulta todos los expedientes",
            onClick = onAllRecordsClick,
            icon = AppIcons.UserAttributes,
        )

        MenuOptionCard(
            title = "Todos los Casos",
            subtitle = "Consulta los casos",
            onClick = onAllCasesClick,
            icon = AppIcons.Folder,
        )

        // V-12: cases assigned to the logged in collaborator
        MenuOptionCard(
            title = "Todos los casos",
            subtitle = "Casos que yo llevo",
            onClick = onMyCasesCLick,
            icon = AppIcons.InboxText,
        )

        onExternalUsersClick?.let { onClick ->
            MenuOptionCard(
                title = "Cuentas externas",
                subtitle = "Control de cuentas",
                onClick = onClick,
                icon = AppIcons.Profile,
            )
        }

        MenuOptionCard(
            title = "Reportes",
            subtitle = "Genera reportes sobre casos",
            onClick = onReportsClick,
            icon = AppIcons.Reports,
        )

        MenuOptionCard(
            title = "Eliminar cuentas",
            subtitle = "Atiende las solicitudes de eliminación recibidas por correo",
            icon = AppIcons.Delete,
            onClick = onDeleteAccountsClick,
        )

        // B-02: The staff reviews the verifications from the list
    }
}

@Suppress("ktlint:standard:function-naming")
@Preview(showBackground = true)
@Composable
private fun RecordsMenuScreenPreview() {
    AdaxIntegraTheme(dynamicColor = false) {
        RecordsMenuScreen(onAllCasesClick = {})
    }
}
