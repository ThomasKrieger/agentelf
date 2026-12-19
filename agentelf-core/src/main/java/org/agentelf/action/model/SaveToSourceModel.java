package org.agentelf.action.model;

import lombok.RequiredArgsConstructor;
import org.agentelf.action.ISaveFile;
import org.agentelf.api.Action;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.llm.outputformat.OutputFormatJavaClass;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

import static org.agentelf.action.SaveFile.createTargetFilePath;

@Component
@RequiredArgsConstructor
public class SaveToSourceModel {

    private final ISaveFile saveFile;

    @Action(arguments = {"toSourceModel"})
    public void saveToSourceModel(ToSourceModel toSourceModel) throws Exception {
        for (ReferenceTypeHandle handle : toSourceModel.getAllTypeHandles()) {
            TypeToSource type = toSourceModel.getType(handle);
            Path targetFile = createTargetFilePath(toSourceModel.getTarget(), handle.packageName(), handle.name());
            saveFile.saveFile(type.getSourceAsString(),targetFile, new OutputFormatJavaClass());
        }
    }

}
