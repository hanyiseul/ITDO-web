import Radio from "@/shared/components/Radio/Radio"
import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"

const basicCode = `<Radio name="schedule" option="1개월 이내" value="1" defaultChecked />
<Radio name="schedule" option="1–3개월" value="2" />
<Radio name="schedule" option="3개월 이후" value="3" />
<Radio name="schedule" option="미정" value="4" />`

const descCode = `<Radio name="plan" option="프로젝트 단위" desc="새 사이트" value="1" defaultChecked />
<Radio name="plan" option="월 단위 운영" desc="오픈 이후" value="2" />`

const disabledCode = `<Radio name="disabled" option="선택할 수 없음" disabled />`

const page = () => {
  return (
    <div className="content">
      <Title
        title="Radio"
        desc="여러 개 중 하나만 고를 때 씁니다. 문의 페이지의 희망 오픈 시기에 들어갑니다."
      />

      <GuideBox
        title="기본"
        desc="같은 묶음은 name을 똑같이 넣어야 하나만 선택됩니다."
        code={basicCode}
        collapsible
      >
        <Radio name="schedule" option="1개월 이내" value="1" defaultChecked />
        <Radio name="schedule" option="1–3개월" value="2" />
        <Radio name="schedule" option="3개월 이후" value="3" />
        <Radio name="schedule" option="미정" value="4" />
      </GuideBox>

      <GuideBox
        title="설명 추가"
        code={descCode}
        collapsible
      >
        <Radio name="plan" option="프로젝트 단위" desc="새 사이트" value="1" defaultChecked />
        <Radio name="plan" option="월 단위 운영" desc="오픈 이후" value="2" />
      </GuideBox>

      <GuideBox
        title="Disabled"
        code={disabledCode}
        collapsible
      >
        <Radio name="disabled" option="선택할 수 없음" disabled />
      </GuideBox>
    </div>
  )
}
export default page
