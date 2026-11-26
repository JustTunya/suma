package edu.bbte.suma.backend.model;

import java.util.Objects;
import java.util.UUID;

public abstract class AbstractEntity {
    private String uid;

    public String getUid() {
        if (uid == null) {
            uid = UUID.randomUUID().toString();
        }

        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AbstractEntity that = (AbstractEntity) o;
        return Objects.equals(getUid(), that.getUid());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getUid());
    }
}
