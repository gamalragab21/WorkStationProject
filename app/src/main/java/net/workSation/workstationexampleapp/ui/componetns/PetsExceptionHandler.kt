package net.workSation.workstationexampleapp.ui.componetns

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import net.worksation.core.common.data.model.exception.PetsException

@Composable
internal fun PetsExceptionHandler(
    exception: PetsException,
    onFinish: (PetsException) -> Unit,
    dialogVisible: Boolean = true,
    onRetryAction: () -> Unit = {}
) {

    var dialogVisibleState by remember { mutableStateOf(dialogVisible) }
    when (exception) {

        is PetsException.Client.Unauthorized -> {
            ShowUnAuthorizedDialog(dialogVisibleState) {
                dialogVisibleState = false
                onFinish(exception)
            }
        }

        else -> {
            ShowAlertDialog(exception, dialogVisibleState, onRetry = {
                onRetryAction()
                dialogVisibleState = false
            }) {
                dialogVisibleState = false
                onFinish(exception)
            }
        }
    }
}