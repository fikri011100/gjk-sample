package com.example.gojeksamplle.transaction.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import com.example.gojeksamplle.R
import com.example.gojeksamplle.transaction.domain.model.PaymentType
import com.example.gojeksamplle.transaction.domain.model.Transaction
import com.example.gojeksamplle.transaction.presentation.config.SectionConfig
import com.example.gojeksamplle.transaction.presentation.config.TransactionSectionId
import com.example.gojeksamplle.transaction.presentation.config.TransactionUiConfig
import java.text.NumberFormat
import java.util.Locale

private val GojekGreen = Color(0xFF00AA13)
private val DarkText = Color(0xFF1C1C1C)
private val MutedText = Color(0xFF5B5F5C)
private val Line = Color(0xFFE0E3E1)

@Composable
fun ServicePickerScreen(onGoRideClick: () -> Unit, onGoCarClick: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Riwayat perjalanan", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = DarkText)
            Spacer(Modifier.height(8.dp))
            Text("Pilih contoh rangkuman transaksi", color = MutedText)
            Spacer(Modifier.height(32.dp))
            ServiceCard("goride", "Detail perjalanan dengan driver", GojekGreen, onGoRideClick)
            Spacer(Modifier.height(14.dp))
            ServiceCard("gocar", "Detail pembayaran dan split bill", Color(0xFF188B46), onGoCarClick)
        }
    }
}

@Composable
private fun ServiceCard(name: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).border(1.dp, Line, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick).padding(20.dp), verticalAlignment = Alignment.CenterVertically
    ) {
        Text(name, color = color, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.width(16.dp))
        Text(subtitle, color = MutedText, modifier = Modifier.weight(1f))
        Text("›", color = color, fontSize = 30.sp)
    }
}

@Composable
fun TransactionSummaryScreen(transaction: Transaction, config: TransactionUiConfig, onBack: () -> Unit) {
    val primary = Color(config.theme.primaryColor)
    Scaffold(
        containerColor = Color.White,
        topBar = {
            Surface(color = Color.White, shadowElevation = 3.dp) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 12.dp, end = 24.dp, top = 16.dp, bottom = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("‹", fontSize = 42.sp, color = DarkText, modifier = Modifier.size(52.dp).clickable(onClick = onBack))
                        Text(
                            text = config.pageTitle,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            letterSpacing = (-0.35).sp,
                            color = DarkText
                        )
                    }
                    HeaderSection(transaction, primary)
                }
            }
        },
        bottomBar = { BottomActions(primary) }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            val visibleSections = config.sections.filter { it.visible && it.id != TransactionSectionId.HEADER }.sortedBy { it.order }
            items(visibleSections.size) { index ->
                val section = visibleSections[index]
                SectionRenderer(section, transaction, primary)
            }
            item { Spacer(Modifier.height(8.dp)) }
        }
    }
}

@Composable
private fun SectionRenderer(section: SectionConfig, transaction: Transaction, primary: Color) {
    when (section.id) {
        TransactionSectionId.HEADER -> HeaderSection(transaction, primary)
        TransactionSectionId.PROMO -> PromoSection(transaction.serviceName, primary)
        TransactionSectionId.RATING -> RatingSection()
        TransactionSectionId.DRIVER -> transaction.driver?.let { DriverSection(it.name, it.vehicle.orEmpty(), it.plateNumber.orEmpty(), primary) }
        TransactionSectionId.INFO_BANNER -> InfoBanner()
        TransactionSectionId.TRIP_DETAIL -> TripSection(transaction, primary)
        TransactionSectionId.PAYMENT_DETAIL -> PaymentSection(transaction, transaction.serviceName.equals("gocar", true))
        TransactionSectionId.ADDITIONAL_ACTION -> SplitBillSection()
    }
    if (section.showDivider) Divider(color = Line, thickness = 1.dp)
}

@Composable
private fun HeaderSection(transaction: Transaction, primary: Color) {
    val isCar = transaction.serviceName.equals("gocar", ignoreCase = true)
    Column(Modifier.padding(horizontal = 20.dp, vertical = 7.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(if (isCar) R.drawable.gocar_muraaah else R.drawable.goride_hemat),
                contentDescription = if (isCar) "GoCar MURAAAH" else "GoRide HEMAT",
                contentScale = ContentScale.Fit,
                modifier = Modifier.width(165.dp).height(50.dp)
            )
            Spacer(Modifier.weight(1f))
            Text("${transaction.transactionDate}, ${transaction.transactionTime}", color = MutedText, fontSize = 13.sp, maxLines = 1)
        }
        Spacer(Modifier.height(7.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(transaction.status, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = DarkText, maxLines = 1)
            Spacer(Modifier.weight(1f))
            Text("Transaksi ${transaction.id}", color = MutedText, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun PromoSection(service: String, primary: Color) {
    val isCar = service.equals("gocar", true)
    Row(Modifier.padding(horizontal = 20.dp, vertical = 10.dp).clip(RoundedCornerShape(16.dp))
        .background(if (isCar) Color(0xFFFFF7D6) else Color(0xFF008C15)).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(40.dp).clip(CircleShape).background(Color.White.copy(alpha = .22f)), contentAlignment = Alignment.Center) {
            Text(if (isCar) "★" else "%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(if (isCar) "GoStar" else "Promo GoRide", color = if (isCar) primary else Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(Modifier.height(2.dp))
            Text(if (isCar) "Dapetin benefit loyalti gratis!" else "Naik lagi, lebih hemat pakai promo pilihanmu.", color = if (isCar) DarkText else Color.White, fontSize = 14.sp, maxLines = 2)
        }
        if (isCar) Text("Join  →", color = DarkText, fontWeight = FontWeight.Bold, modifier = Modifier.clip(RoundedCornerShape(18.dp)).background(Color(0xFFFFDC22)).padding(horizontal = 12.dp, vertical = 8.dp))
    }
}

@Composable
private fun RatingSection() {
    var selected by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxWidth().padding(vertical = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Kasih rating ke driver, yuk", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = DarkText)
        Spacer(Modifier.height(8.dp))
        Row {
            repeat(5) { index ->
                Text(if (index < selected) "★" else "☆", fontSize = 42.sp, color = if (index < selected) Color(0xFFFFB400) else Color(0xFFBFC2C1),
                    modifier = Modifier.clickable { selected = index + 1 }.padding(horizontal = 3.dp))
            }
        }
    }
}

@Composable
private fun DriverSection(name: String, vehicle: String, plate: String, primary: Color) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(62.dp).clip(CircleShape).background(Color(0xFFD4E5D0)), contentAlignment = Alignment.Center) {
            Text("AR", color = primary, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
        }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(name, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkText)
            Spacer(Modifier.height(3.dp))
            Text("$vehicle  •  $plate", color = MutedText, fontSize = 16.sp)
        }
        ContactCircle("☎")
        Spacer(Modifier.width(10.dp))
        ContactCircle("✉")
    }
}

@Composable
private fun ContactCircle(symbol: String) {
    Box(Modifier.size(48.dp).clip(CircleShape).background(Color(0xFFF1F2F1)), contentAlignment = Alignment.Center) {
        Text(symbol, color = Color(0xFF9A9D9B), fontSize = 21.sp)
    }
}

@Composable
private fun InfoBanner() {
    Row(Modifier.padding(horizontal = 20.dp, vertical = 8.dp).clip(RoundedCornerShape(18.dp)).background(Color(0xFFF0F1F0)).padding(12.dp)) {
        Text("i", modifier = Modifier.size(24.dp).clip(CircleShape).background(MutedText).padding(top = 2.dp), color = Color.White, fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center)
        Spacer(Modifier.width(12.dp))
        Text("Ada yang ketinggalan? Kamu bisa hubungin driver maksimal selama 6 jam setelah perjalanan selesai.", color = DarkText, fontSize = 14.sp, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun TripSection(transaction: Transaction, primary: Color) {
    Column(Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
        Text("Detail perjalanan", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkText)
        Spacer(Modifier.height(18.dp))
        TripPoint("↑", primary, "Lokasi jemput", transaction.trip.pickup)
        Spacer(Modifier.height(12.dp))
        TripPoint("●", Color(0xFFFF7800), "Lokasi tujuan  •  ${transaction.trip.distanceKm?.toString()?.replace('.', ',')} km", transaction.trip.destination)
    }
}

@Composable
private fun TripPoint(symbol: String, color: Color, label: String, place: String) {
    Row(verticalAlignment = Alignment.Top) {
        Box(Modifier.size(32.dp).clip(CircleShape).background(color), contentAlignment = Alignment.Center) { Text(symbol, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.padding(top = 1.dp)) {
            Text(label, color = MutedText, fontSize = 15.sp)
            Spacer(Modifier.height(4.dp))
            Text(place, color = DarkText, fontWeight = FontWeight.Bold, fontSize = 20.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun PaymentSection(transaction: Transaction, detailed: Boolean) {
    Column(Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
        if (detailed) { Text("Detail pembayaran", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkText); Spacer(Modifier.height(16.dp)) }
        transaction.payments.forEach { payment ->
            val strong = detailed && payment.type == PaymentType.TOTAL
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(payment.label, color = DarkText, fontWeight = if (strong) FontWeight.Bold else FontWeight.Normal, fontSize = 16.sp)
                Text(formatAmount(payment.amount, payment.type == PaymentType.OTHER), color = DarkText, fontWeight = if (strong) FontWeight.Bold else FontWeight.SemiBold, fontSize = 16.sp)
            }
        }
    }
}

private fun formatAmount(amount: Long, plain: Boolean): String = if (plain) amount.toString() else "Rp" + NumberFormat.getNumberInstance(Locale("id", "ID")).format(amount)

@Composable
private fun SplitBillSection() {
    Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFF357CDB)).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
        Text("✂", color = Color.White, fontSize = 25.sp)
        Spacer(Modifier.width(14.dp))
        Text("Tap di sini untuk split Rp139.400.", color = Color.White, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
        Text("›", color = Color.White, fontSize = 28.sp)
    }
}

@Composable
private fun BottomActions(primary: Color) {
    Surface(shadowElevation = 10.dp, color = Color.White) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = {}, modifier = Modifier.weight(1f).height(54.dp), shape = RoundedCornerShape(28.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = primary)) { Text("Bantuan", fontWeight = FontWeight.Bold, fontSize = 17.sp) }
            Button(onClick = {}, modifier = Modifier.weight(1.12f).height(54.dp), shape = RoundedCornerShape(28.dp), colors = ButtonDefaults.buttonColors(containerColor = primary)) { Text("Download bukti", fontWeight = FontWeight.Bold, fontSize = 17.sp) }
        }
    }
}
