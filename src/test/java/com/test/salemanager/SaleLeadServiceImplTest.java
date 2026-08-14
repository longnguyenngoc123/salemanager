package com.test.salemanager;

import com.test.salemanager.dto.ActivitiesRequestDTO;
import com.test.salemanager.dto.ActivitiesResponseDTO;
import com.test.salemanager.dto.SaleLeadRequestDTO;
import com.test.salemanager.dto.SaleLeadResponseDTO;
import com.test.salemanager.entity.Activities;
import com.test.salemanager.entity.SaleLead;
import com.test.salemanager.exception.ResourceNotFoundException;
import com.test.salemanager.repository.ActivitiesRepository;
import com.test.salemanager.repository.SaleLeadRepository;
import com.test.salemanager.service.SaleLeadServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SaleLeadServiceImplTest {

	@Mock
	private SaleLeadRepository saleLeadRepository;

	@Mock
	private ActivitiesRepository activityRepository;

	@InjectMocks
	private SaleLeadServiceImpl saleLeadService;

	private SaleLead lead;
	private SaleLeadRequestDTO leadRequest;

	@BeforeEach
	void setUp() {
		lead = new SaleLead();
		lead.setId(1L);
		lead.setCustomerName("Alan Joe");
		lead.setEmail("alan@mail.com");
		lead.setStatus("NEW");

		leadRequest = new SaleLeadRequestDTO();
		leadRequest.setCustomerName("Alan Joe");
		leadRequest.setEmail("alan@mail.com");
		leadRequest.setStatus("NEW");
	}

	@Test
	void createSaleLeadSuccess() {
		when(saleLeadRepository.save(any(SaleLead.class))).thenReturn(lead);
		SaleLeadResponseDTO response = saleLeadService.createLead(leadRequest);
		assertThat(response).isNotNull();
		assertThat(response.getId()).isEqualTo(1L);
		assertEquals(response.getCustomerName(), "Alan Joe");
		assertEquals(response.getEmail(), "alan@mail.com");
		verify(saleLeadRepository, times(1)).save(any(SaleLead.class));
	}

	@Test
	void getAllLeadSuccess() {
		when(saleLeadRepository.findAll()).thenReturn(List.of(lead));
		List<SaleLeadResponseDTO> leads = saleLeadService.getAllLeads();
		assertThat(leads.get(0).getCustomerName()).isEqualTo("Alan Joe");
		verify(saleLeadRepository, times(1)).findAll();
	}

	@Test
	void getLeadByIdSuccess() {
		when(saleLeadRepository.findById(1L)).thenReturn(Optional.of(lead));
		SaleLeadResponseDTO response = saleLeadService.getLeadById(1L);
		assertThat(response).isNotNull();
		assertThat(response.getId()).isEqualTo(1L);
		verify(saleLeadRepository, times(1)).findById(1L);
	}

	@Test
	void leadNotFoundException() {
		when(saleLeadRepository.findById(100L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> saleLeadService.getLeadById(100L))
				.isInstanceOf(ResourceNotFoundException.class)
				.hasMessageContaining("Lead not found with id: 100");

		verify(saleLeadRepository, times(1)).findById(100L);
	}

	@Test
	void addActivitiesSuccess() {
		ActivitiesRequestDTO activityRequest = new ActivitiesRequestDTO();
		activityRequest.setNote("Sale lead activities");

		Activities savedActivity = new Activities();
		savedActivity.setId(10L);
		savedActivity.setNote("Sale lead activities");
		savedActivity.setTimestamp(LocalDateTime.now());
		savedActivity.setSaleLead(lead);

		when(saleLeadRepository.findById(1L)).thenReturn(Optional.of(lead));
		when(activityRepository.save(any(Activities.class))).thenReturn(savedActivity);

		ActivitiesResponseDTO response = saleLeadService.addActivity(1L, activityRequest);

		assertThat(response).isNotNull();
		assertThat(response.getId()).isEqualTo(10L);
		assertThat(response.getNote()).isEqualTo("Sale lead activities");

		verify(saleLeadRepository, times(1)).findById(1L);
		verify(activityRepository, times(1)).save(any(Activities.class));
	}

	@Test
	void leadNotFoundAddActivities() {
		ActivitiesRequestDTO activityRequest = new ActivitiesRequestDTO();
		activityRequest.setNote("Sale lead activities");

		when(saleLeadRepository.findById(101L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> saleLeadService.addActivity(101L, activityRequest))
				.isInstanceOf(ResourceNotFoundException.class)
				.hasMessageContaining("Lead not found with id: 101");

		verify(saleLeadRepository, times(1)).findById(101L);
		verify(activityRepository, never()).save(any(Activities.class));
	}


}
