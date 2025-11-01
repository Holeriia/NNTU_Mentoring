package com.company.nntu_mentoring.entity;

import io.jmix.core.annotation.TenantId;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@JmixEntity
@Table(name = "APPLICATION", indexes = {
        @Index(name = "IDX_APPLICATION_INITIATOR", columnList = "INITIATOR_ID"),
        @Index(name = "IDX_APPLICATION_APPROVED_RECIPIENT", columnList = "APPROVED_RECIPIENT_ID")
})
@Entity
public class Application {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @TenantId
    @Column(name = "SYS_TENANT_ID")
    private String sysTenantId;

    @InstanceName
    @Column(name = "TITLE")
    private String title;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "PROCESS_DIRECTION")
    private String processDirection;

    @JoinColumn(name = "INITIATOR_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private User initiator;

    @JoinColumn(name = "APPROVED_RECIPIENT_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private User approvedRecipient;

    @Column(name = "CURRENT_PRIORITY_INDEX")
    private Integer currentPriorityIndex;

    @OneToMany(mappedBy = "application")
    private List<MentorPriority> priorities;

    @OneToMany(mappedBy = "application")
    private List<ApplicationClarification> clarifications;

    public String getSysTenantId() {
        return sysTenantId;
    }

    public void setSysTenantId(String sysTenantId) {
        this.sysTenantId = sysTenantId;
    }

    public List<ApplicationClarification> getClarifications() {
        return clarifications;
    }

    public void setClarifications(List<ApplicationClarification> clarifications) {
        this.clarifications = clarifications;
    }

    public List<MentorPriority> getPriorities() {
        return priorities;
    }

    public void setPriorities(List<MentorPriority> priorities) {
        this.priorities = priorities;
    }

    public Integer getCurrentPriorityIndex() {
        return currentPriorityIndex;
    }

    public void setCurrentPriorityIndex(Integer currentPriorityIndex) {
        this.currentPriorityIndex = currentPriorityIndex;
    }

    public User getApprovedRecipient() {
        return approvedRecipient;
    }

    public void setApprovedRecipient(User approvedRecipient) {
        this.approvedRecipient = approvedRecipient;
    }

    public User getInitiator() {
        return initiator;
    }

    public void setInitiator(User initiator) {
        this.initiator = initiator;
    }

    public ProcessDirection getProcessDirection() {
        return processDirection == null ? null : ProcessDirection.fromId(processDirection);
    }

    public void setProcessDirection(ProcessDirection processDirection) {
        this.processDirection = processDirection == null ? null : processDirection.getId();
    }

    public ApplicationStatus getStatus() {
        return status == null ? null : ApplicationStatus.fromId(status);
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status == null ? null : status.getId();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}