package com.dexterBlaze.LMS.utils;

import com.dexterBlaze.LMS.dto.BookDto;
import com.dexterBlaze.LMS.dto.BookIssueDto;
import com.dexterBlaze.LMS.dto.MemberDto;
import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.entity.BookIssue;
import com.dexterBlaze.LMS.entity.Member;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface GenericMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void BookIssueDtoToBookIssue(BookIssueDto bookIssueDto, @MappingTarget BookIssue bookIssue);
                                    //source                //map to
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void BookDtoToBook(BookDto bookDto, @MappingTarget Book book);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void MemberDtoToMember(MemberDto memberDto, @MappingTarget Member member);
}
