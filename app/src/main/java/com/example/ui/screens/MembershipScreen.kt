package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.StoryCatalog
import com.example.data.model.MembershipPlan
import com.example.ui.components.AdinkraGoldDivider
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedBronzeText
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.ObsidianOutline
import com.example.ui.theme.ParchmentText

@Composable
fun MembershipScreen(
    activePlanId: String,
    onSelectPlanPreview: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val plans = StoryCatalog.membershipPlans

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianNight),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = stringResource(R.string.membership_title),
                    style = MaterialTheme.typography.headlineLarge,
                    color = IvoryText,
                )
                Text(
                    text = stringResource(R.string.membership_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = ParchmentText,
                )
            }

            plans.forEach { plan ->
                MembershipPlanCard(
                    plan = plan,
                    isActive = activePlanId == plan.id,
                    onSelect = { onSelectPlanPreview(plan.id) },
                )
            }

            AdinkraGoldDivider()

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = ObsidianCard,
                border = BorderStroke(1.dp, ObsidianOutline),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(R.string.plan_preview_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedBronzeText,
                    modifier = Modifier.padding(16.dp),
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun MembershipPlanCard(
    plan: MembershipPlan,
    isActive: Boolean,
    onSelect: () -> Unit,
) {
    val borderColor = if (isActive || plan.isHighlighted) GoldPrimary else ObsidianOutline
    val backgroundBrush = if (plan.isHighlighted) {
        Brush.verticalGradient(listOf(GoldContainer.copy(alpha = 0.8f), ObsidianCard))
    } else {
        Brush.verticalGradient(listOf(ObsidianCard, ObsidianCard))
    }

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = ObsidianCard,
        border = BorderStroke(if (isActive) 2.dp else if (plan.isHighlighted) 1.5.dp else 1.dp, borderColor),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(backgroundBrush)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (plan.isHighlighted) {
                        Icon(
                            imageVector = Icons.Rounded.WorkspacePremium,
                            contentDescription = null,
                            tint = GoldBright,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    Text(
                        text = plan.name,
                        style = MaterialTheme.typography.headlineSmall,
                        color = IvoryText,
                    )
                }

                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = if (isActive) GoldPrimary else if (plan.isHighlighted) GoldContainer else ObsidianNight,
                    border = if (isActive) null else BorderStroke(1.dp, if (plan.isHighlighted) GoldPrimary else ObsidianOutline),
                ) {
                    Text(
                        text = if (isActive) stringResource(R.string.plan_active_label).uppercase() else plan.badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isActive) ObsidianNight else if (plan.isHighlighted) GoldBright else ParchmentText,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = plan.price,
                    style = MaterialTheme.typography.displayMedium.copy(
                        color = if (plan.isHighlighted) GoldBright else IvoryText,
                    ),
                )
                Text(
                    text = plan.cadence,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ParchmentText,
                    modifier = Modifier.padding(bottom = 5.dp),
                )
            }

            Text(
                text = plan.description,
                style = MaterialTheme.typography.bodyMedium,
                color = ParchmentText,
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                plan.features.forEach { feature ->
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = if (plan.isHighlighted) GoldBright else GoldPrimary.copy(alpha = 0.7f),
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(17.dp),
                        )
                        Text(
                            text = feature,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = IvoryText.copy(alpha = 0.92f),
                        )
                    }
                }
            }

            if (isActive) {
                OutlinedButton(
                    onClick = {},
                    enabled = false,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                ) {
                    Text(
                        text = stringResource(R.string.plan_active_label),
                        style = MaterialTheme.typography.labelLarge,
                        color = GoldBright,
                    )
                }
            } else {
                Button(
                    onClick = onSelect,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (plan.isHighlighted) GoldPrimary else ObsidianNight,
                        contentColor = if (plan.isHighlighted) ObsidianNight else IvoryText,
                    ),
                    border = if (plan.isHighlighted) null else BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("select_plan_${plan.id}"),
                ) {
                    Text(
                        text = stringResource(
                            if (plan.isHighlighted) R.string.plan_select_gold else R.string.plan_select_free,
                        ),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                }
            }
        }
    }
}
