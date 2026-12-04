package com.todayit.course.dto.response;

import com.todayit.course.entity.CourseStatus;
import com.todayit.course.entity.CourseTransport;
import com.todayit.course.service.model.DraftCourseCardResult;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 임시저장 코스 목록 조회의 코스 카드 응답입니다.
 *
 * <p>확정 전 AI 생성 필드({@code title}, {@code themes}, {@code courseSummary}, {@code beforeVisit})와 공개
 * 범위({@code visibility})는 포함하지 않습니다.
 *
 * @param courseId 코스 식별자
 * @param status 코스 상태 (DRAFT)
 * @param version 저장된 초안 버전
 * @param thumbnailUrl 대표 썸네일 이미지 URL, 없으면 null
 * @param region 코스 지역 요약 정보, 없으면 null
 * @param transport 저장된 이동수단 (CAR, WALKING, PUBLIC_TRANSPORT), 미입력 시 null
 * @param startAt 방문 시작 일시, 미입력 시 null
 * @param endAt 방문 종료 일시, 미입력 시 null
 * @param placeCount 포함된 방문 장소 수
 * @param places 방문 순서 오름차순으로 정렬된 장소 목록
 * @param createdAt 최초 생성 일시
 * @param updatedAt 최근 임시저장 일시, 미수정 시 null
 */
@Schema(description = "임시저장 코스 목록 카드 응답")
public record DraftCourseCardResponse(
    @Schema(description = "코스 식별자입니다.", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        int courseId,
    @Schema(
            description = "코스 상태입니다. 항상 DRAFT를 반환합니다.",
            example = "DRAFT",
            requiredMode = Schema.RequiredMode.REQUIRED)
        CourseStatus status,
    @Schema(
            description = "저장된 초안 버전입니다.",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
        long version,
    @Schema(
            description = "첫 번째 방문 장소의 대표 썸네일 이미지 URL입니다. 장소나 이미지가 없으면 null입니다.",
            example = "https://example.com/place.jpg",
            nullable = true,
            requiredMode = Schema.RequiredMode.REQUIRED)
        String thumbnailUrl,
    @Schema(
            description = "코스 지역 요약 정보입니다. 설정된 지역이 없으면 null입니다.",
            nullable = true,
            requiredMode = Schema.RequiredMode.REQUIRED)
        CourseConditionRegionResponse region,
    @Schema(
            description = "저장된 이동수단입니다. (CAR, WALKING, PUBLIC_TRANSPORT) 미입력 시 null입니다.",
            example = "WALKING",
            nullable = true,
            requiredMode = Schema.RequiredMode.REQUIRED)
        CourseTransport transport,
    @Schema(
            description = "저장된 방문 시작 일시입니다. 미입력 시 null입니다.",
            example = "2026-12-01T10:00:00",
            nullable = true,
            requiredMode = Schema.RequiredMode.REQUIRED)
        LocalDateTime startAt,
    @Schema(
            description = "저장된 방문 종료 일시입니다. 미입력 시 null입니다.",
            example = "2026-12-01T14:00:00",
            nullable = true,
            requiredMode = Schema.RequiredMode.REQUIRED)
        LocalDateTime endAt,
    @Schema(
            description = "코스에 포함된 방문 장소 수입니다.",
            example = "2",
            requiredMode = Schema.RequiredMode.REQUIRED)
        int placeCount,
    @Schema(
            description = "방문 순서(order) 오름차순으로 정렬된 장소 목록입니다.",
            requiredMode = Schema.RequiredMode.REQUIRED)
        List<CoursePlaceResponse> places,
    @Schema(
            description = "최초 생성 일시입니다.",
            example = "2026-12-01T09:00:00",
            requiredMode = Schema.RequiredMode.REQUIRED)
        LocalDateTime createdAt,
    @Schema(
            description = "최근 임시저장 일시입니다. 최초 저장 이후 수정된 적 없으면 null입니다.",
            example = "2026-12-01T09:30:00",
            nullable = true,
            requiredMode = Schema.RequiredMode.REQUIRED)
        LocalDateTime updatedAt) {

  /**
   * 장소 목록을 방어적으로 복사합니다.
   *
   * @param courseId 코스 식별자
   * @param status 코스 상태
   * @param version 저장된 초안 버전
   * @param thumbnailUrl 대표 썸네일 이미지 URL
   * @param region 코스 지역 요약 정보
   * @param transport 저장된 이동수단
   * @param startAt 방문 시작 일시
   * @param endAt 방문 종료 일시
   * @param placeCount 포함된 방문 장소 수
   * @param places 방문 순서 오름차순으로 정렬된 장소 목록
   * @param createdAt 최초 생성 일시
   * @param updatedAt 최근 임시저장 일시
   */
  public DraftCourseCardResponse {
    places = places == null ? List.of() : List.copyOf(places);
  }

  /**
   * 서비스 결과 모델을 임시저장 코스 카드 응답 DTO로 변환합니다.
   *
   * @param result 임시저장 코스 카드 결과 모델
   * @return 임시저장 코스 카드 응답 DTO
   */
  public static DraftCourseCardResponse from(DraftCourseCardResult result) {
    List<CoursePlaceResponse> placeResponses =
        result.places().stream().map(CoursePlaceResponse::from).toList();
    return new DraftCourseCardResponse(
        result.courseId(),
        result.status(),
        result.version(),
        result.thumbnailUrl(),
        CourseConditionRegionResponse.from(result.region()),
        result.transport(),
        result.startAt(),
        result.endAt(),
        result.placeCount(),
        placeResponses,
        result.createdAt(),
        result.updatedAt());
  }
}
