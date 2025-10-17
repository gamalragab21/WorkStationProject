package net.workSation.workstationexampleapp.ui.componetns

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import net.workSation.workstationexampleapp.R
import net.worksation.core.common.data.model.exception.PetsException

@Composable
internal fun PetsUiStateHandler(
    isLoading: Boolean = false,
    exception: PetsException? = null,
    noDataFound: Boolean = false,
    onFinish: (PetsException) -> Unit = {},
    screenContent: @Composable () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        screenContent()
        if (noDataFound) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.no_data_found),
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        if (isLoading) AnimatedCircularProgressWithLogo()

        // Optional: Handle exceptions
        exception?.let {
            PetsExceptionHandler(it, onFinish) {
                // retry action clicked....
                // TODO: look here ... how we can do that ??  \
            }
        }
    }
}

